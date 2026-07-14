from pathlib import Path

from docx import Document
from docx.enum.section import WD_SECTION
from docx.enum.table import WD_CELL_VERTICAL_ALIGNMENT
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml import OxmlElement
from docx.oxml.ns import qn
from docx.shared import Cm, Pt, RGBColor


OUTPUT = Path("Android开发实习简历模板_开眼项目.docx")

NAVY = "17324D"
TEAL = "0F766E"
MUTED = "5F6B7A"
LIGHT = "EAF1F5"
INK = "1F2937"


def set_run_font(run, size, color=INK, bold=False):
    run.font.name = "Microsoft YaHei"
    run._element.rPr.rFonts.set(qn("w:eastAsia"), "Microsoft YaHei")
    run._element.rPr.rFonts.set(qn("w:ascii"), "Aptos")
    run._element.rPr.rFonts.set(qn("w:hAnsi"), "Aptos")
    run.font.size = Pt(size)
    run.font.color.rgb = RGBColor.from_string(color)
    run.bold = bold


def shade_cell(cell, fill):
    tc_pr = cell._tc.get_or_add_tcPr()
    shading = OxmlElement("w:shd")
    shading.set(qn("w:fill"), fill)
    tc_pr.append(shading)


def set_cell_margins(cell, top=80, start=120, bottom=80, end=120):
    tc = cell._tc
    tc_pr = tc.get_or_add_tcPr()
    tc_mar = tc_pr.first_child_found_in("w:tcMar")
    if tc_mar is None:
        tc_mar = OxmlElement("w:tcMar")
        tc_pr.append(tc_mar)
    for side, value in (("top", top), ("start", start), ("bottom", bottom), ("end", end)):
        node = tc_mar.find(qn(f"w:{side}"))
        if node is None:
            node = OxmlElement(f"w:{side}")
            tc_mar.append(node)
        node.set(qn("w:w"), str(value))
        node.set(qn("w:type"), "dxa")


def set_table_widths(table, widths_cm):
    table.autofit = False
    for row in table.rows:
        for cell, width in zip(row.cells, widths_cm):
            cell.width = Cm(width)


def add_rule(paragraph, color=NAVY, size="10"):
    p_pr = paragraph._p.get_or_add_pPr()
    p_bdr = OxmlElement("w:pBdr")
    bottom = OxmlElement("w:bottom")
    bottom.set(qn("w:val"), "single")
    bottom.set(qn("w:sz"), size)
    bottom.set(qn("w:space"), "4")
    bottom.set(qn("w:color"), color)
    p_bdr.append(bottom)
    p_pr.append(p_bdr)


def add_section_heading(doc, title):
    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(9)
    p.paragraph_format.space_after = Pt(5)
    p.paragraph_format.line_spacing = 1.0
    run = p.add_run(title)
    set_run_font(run, 11.5, NAVY, bold=True)
    add_rule(p, TEAL, "8")


def add_body(doc, text, bold_prefix=None):
    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(3)
    p.paragraph_format.line_spacing = 1.18
    if bold_prefix and text.startswith(bold_prefix):
        run = p.add_run(bold_prefix)
        set_run_font(run, 10.2, INK, bold=True)
        run = p.add_run(text[len(bold_prefix):])
        set_run_font(run, 10.2)
    else:
        run = p.add_run(text)
        set_run_font(run, 10.2)
    return p


def add_bullet(doc, text):
    p = doc.add_paragraph(style="List Bullet")
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(2)
    p.paragraph_format.line_spacing = 1.14
    run = p.add_run(text)
    set_run_font(run, 10.0)
    return p


def add_project_header(doc, name, period):
    table = doc.add_table(rows=1, cols=2)
    table.autofit = False
    set_table_widths(table, [13.3, 4.0])
    left, right = table.rows[0].cells
    left.vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER
    right.vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER
    set_cell_margins(left, top=40, bottom=40)
    set_cell_margins(right, top=40, bottom=40)
    p = left.paragraphs[0]
    p.paragraph_format.space_after = Pt(0)
    run = p.add_run(name)
    set_run_font(run, 10.7, INK, bold=True)
    p = right.paragraphs[0]
    p.alignment = WD_ALIGN_PARAGRAPH.RIGHT
    p.paragraph_format.space_after = Pt(0)
    run = p.add_run(period)
    set_run_font(run, 9.6, MUTED)


def add_skills_table(doc):
    table = doc.add_table(rows=3, cols=2)
    table.autofit = False
    set_table_widths(table, [2.8, 14.5])
    rows = [
        ("开发语言", "Kotlin；熟悉协程、Flow / StateFlow、面向对象基础"),
        ("Android", "Jetpack Compose、MVVM、Hilt、Navigation3、ViewModel、Lifecycle"),
        ("数据与网络", "Retrofit、OkHttp、Gson、Room、Coil、Media3 / ExoPlayer"),
    ]
    for row, (label, content) in zip(table.rows, rows):
        for cell in row.cells:
            cell.vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER
            set_cell_margins(cell, top=55, bottom=55)
        shade_cell(row.cells[0], LIGHT)
        p = row.cells[0].paragraphs[0]
        p.paragraph_format.space_after = Pt(0)
        run = p.add_run(label)
        set_run_font(run, 9.8, NAVY, bold=True)
        p = row.cells[1].paragraphs[0]
        p.paragraph_format.space_after = Pt(0)
        run = p.add_run(content)
        set_run_font(run, 9.8)
    return table


def build():
    doc = Document()
    section = doc.sections[0]
    section.page_width = Cm(21.0)
    section.page_height = Cm(29.7)
    section.top_margin = Cm(1.35)
    section.bottom_margin = Cm(1.25)
    section.left_margin = Cm(1.45)
    section.right_margin = Cm(1.45)
    section.header_distance = Cm(0.7)
    section.footer_distance = Cm(0.7)

    styles = doc.styles
    normal = styles["Normal"]
    normal.font.name = "Microsoft YaHei"
    normal._element.rPr.rFonts.set(qn("w:eastAsia"), "Microsoft YaHei")
    normal.font.size = Pt(10.2)

    # Resume header: name, target role, and editable contact information.
    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(1)
    run = p.add_run("[姓名]")
    set_run_font(run, 23, NAVY, bold=True)
    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(5)
    run = p.add_run("Android 开发实习生")
    set_run_font(run, 11.5, TEAL, bold=True)
    add_rule(p, NAVY, "12")

    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(2)
    p.paragraph_format.space_after = Pt(5)
    p.paragraph_format.line_spacing = 1.1
    run = p.add_run("[手机号码]  |  [邮箱]  |  [所在城市]  |  [GitHub / Gitee 链接]")
    set_run_font(run, 9.7, MUTED)

    add_section_heading(doc, "求职意向")
    add_body(doc, "目标岗位：Android 开发实习生    |    到岗时间：[可填写]    |    实习时长：[可填写]")

    add_section_heading(doc, "教育经历")
    add_project_header(doc, "[学校名称]  |  [专业名称]  |  本科 / 硕士", "[20XX.09 - 20XX.06]")
    add_body(doc, "主修课程：[Android 开发 / 数据结构 / 操作系统 / 计算机网络等，按实际填写]    GPA / 排名：[按实际填写]")

    add_section_heading(doc, "专业技能")
    add_skills_table(doc)

    add_section_heading(doc, "项目经历")
    add_project_header(doc, "开眼视频 Android 客户端复刻  |  独立开发", "[20XX.XX - 至今]")
    add_body(doc, "项目简介：基于 Kotlin 与 Jetpack Compose 开发的视频内容应用，复刻发现、推荐、日报、社区、视频详情、收藏与个人中心等核心流程。")
    add_bullet(doc, "采用 MVVM 分层，将 UI、ViewModel、Repository、网络与本地数据层分离；通过 Hilt 管理 Retrofit、Room、Repository 等依赖。")
    add_bullet(doc, "接入 Retrofit + OkHttp + Gson 请求开眼接口；根据服务端卡片 type 解析并映射为 UI 模型，实现发现页横向卡片、轮播图、推荐流和日报流。")
    add_bullet(doc, "使用 Navigation3 构建类型安全导航，通过 @Serializable 路由传递 videoId、url；为每个导航 entry 配置可保存 UI 状态与独立 ViewModelStore。")
    add_bullet(doc, "使用 Room 实现收藏的本地持久化与 StateFlow 实时更新；详情页支持收藏状态切换、相关视频推荐与返回栈恢复。")
    add_bullet(doc, "使用 Media3 / ExoPlayer 播放视频，结合 LifecycleEventObserver 在页面暂停或停止时暂停播放，并实现 Dialog 全屏播放与系统栏控制。")

    add_section_heading(doc, "个人优势")
    add_body(doc, "[示例：能够独立完成需求拆分、接口联调、页面开发与问题排查；重视代码分层、状态管理和用户体验。请根据真实经历修改。]")

    footer = section.footer
    p = footer.paragraphs[0]
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(0)
    run = p.add_run("简历模板 - 请将方括号中的内容替换为真实信息")
    set_run_font(run, 8.2, MUTED)

    doc.core_properties.title = "Android 开发实习简历模板"
    doc.core_properties.subject = "开眼视频 Android 客户端项目简历模板"
    doc.core_properties.author = ""
    doc.save(OUTPUT)
    print(OUTPUT.resolve())


if __name__ == "__main__":
    build()
