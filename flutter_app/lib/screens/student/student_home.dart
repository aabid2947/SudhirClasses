import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';
import 'attendance_screen.dart';
import 'fees_screen.dart';
import 'marks_screen.dart';
import 'homework_screen.dart';
import 'subjects_screen.dart';
import 'question_papers_screen.dart';
import 'timetable_screen.dart';
import 'exam_timetable_screen.dart';
import 'forum_screen.dart';
import 'calendar_screen.dart';
import 'about_screen.dart';

class StudentHome extends StatelessWidget {
  const StudentHome({super.key});

  static final _features = <_Feature>[
    _Feature('Attendance', Icons.fact_check_outlined, AppColors.tealGradient, () => const AttendanceScreen()),
    _Feature('Test Marks', Icons.bar_chart_rounded, AppColors.violetGradient, () => const MarksScreen()),
    _Feature('Homework', Icons.assignment_outlined, AppColors.amberGradient, () => const HomeworkScreen()),
    _Feature('Fees', Icons.payments_outlined, AppColors.coralGradient, () => const FeesScreen()),
    _Feature('Subjects', Icons.menu_book_outlined, AppColors.heroGradient, () => const SubjectsScreen()),
    _Feature('Timetable', Icons.schedule_outlined, AppColors.tealGradient, () => const TimetableScreen()),
    _Feature('Question Papers', Icons.description_outlined, AppColors.violetGradient, () => const QuestionPapersScreen()),
    _Feature('Exam Schedule', Icons.event_note_outlined, AppColors.coralGradient, () => const ExamTimetableScreen()),
    _Feature('Calendar', Icons.calendar_month_outlined, AppColors.amberGradient, () => const CalendarScreen()),
    _Feature('Forum', Icons.forum_outlined, AppColors.heroGradient, () => const ForumScreen()),
    _Feature('Institute', Icons.info_outline, AppColors.tealGradient, () => const AboutScreen()),
  ];

  @override
  Widget build(BuildContext context) {
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      children: [
        _greeting(context),
        const SizedBox(height: 18),
        _statsRow(context),
        const SizedBox(height: 8),
        const SectionHeader('Next class'),
        _nextClassCard(context),
        const SectionHeader('Quick access'),
        _grid(context),
        const SizedBox(height: 8),
        const SectionHeader('Pending homework'),
        ...Mock.homework().where((h) => !h.done).take(3).map((h) => Padding(
              padding: const EdgeInsets.only(bottom: 12),
              child: SoftCard(
                onTap: () => _open(context, const HomeworkScreen()),
                child: Row(
                  children: [
                    GradientIcon(Icons.assignment_outlined, [h.color, h.color], size: 42),
                    const SizedBox(width: 14),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(h.title,
                              maxLines: 1,
                              overflow: TextOverflow.ellipsis,
                              style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                          const SizedBox(height: 3),
                          Text('${h.subject} · due ${_dm(h.due)}',
                              style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                        ],
                      ),
                    ),
                    const Icon(Icons.chevron_right, color: AppColors.inkSoft),
                  ],
                ),
              ),
            )),
      ],
    );
  }

  Widget _greeting(BuildContext context) {
    return Row(
      children: [
        Expanded(
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text('Good morning,',
                  style: TextStyle(color: AppColors.inkSoft, fontSize: 14, fontWeight: FontWeight.w500)),
              const SizedBox(height: 2),
              Text(Mock.student.name.split(' ').first,
                  style: const TextStyle(fontSize: 24, fontWeight: FontWeight.w800)),
              const SizedBox(height: 2),
              Text(Mock.student.subtitle, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
            ],
          ),
        ),
        const Avatar('AS', size: 52),
      ],
    );
  }

  Widget _statsRow(BuildContext context) {
    return Row(
      children: [
        Expanded(child: _stat('Attendance', '88%', Icons.fact_check_outlined, AppColors.tealGradient)),
        const SizedBox(width: 12),
        Expanded(child: _stat('Avg. Score', '81%', Icons.trending_up_rounded, AppColors.violetGradient)),
        const SizedBox(width: 12),
        Expanded(child: _stat('Due Fees', '₹24k', Icons.payments_outlined, AppColors.coralGradient)),
      ],
    );
  }

  Widget _stat(String label, String value, IconData icon, List<Color> g) {
    return Container(
      padding: const EdgeInsets.all(14),
      decoration: BoxDecoration(
        gradient: LinearGradient(colors: g, begin: Alignment.topLeft, end: Alignment.bottomRight),
        borderRadius: BorderRadius.circular(20),
        boxShadow: [BoxShadow(color: g.last.withOpacity(0.3), blurRadius: 14, offset: const Offset(0, 8))],
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Icon(icon, color: Colors.white, size: 22),
          const SizedBox(height: 14),
          Text(value, style: const TextStyle(color: Colors.white, fontSize: 20, fontWeight: FontWeight.w800)),
          const SizedBox(height: 2),
          Text(label, style: TextStyle(color: Colors.white.withOpacity(0.9), fontSize: 11.5)),
        ],
      ),
    );
  }

  Widget _nextClassCard(BuildContext context) {
    final slot = Mock.timetable().first;
    return SoftCard(
      onTap: () => _open(context, const TimetableScreen()),
      padding: const EdgeInsets.all(18),
      child: Row(
        children: [
          Container(
            width: 54,
            height: 54,
            decoration: BoxDecoration(
              color: slot.color.withOpacity(0.12),
              borderRadius: BorderRadius.circular(16),
            ),
            child: Icon(Icons.science_outlined, color: slot.color, size: 28),
          ),
          const SizedBox(width: 14),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(slot.subject, style: const TextStyle(fontWeight: FontWeight.w800, fontSize: 16)),
                const SizedBox(height: 3),
                Text('${slot.teacher} · ${slot.room}',
                    style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
              ],
            ),
          ),
          Column(
            crossAxisAlignment: CrossAxisAlignment.end,
            children: [
              StatusPill('Now', AppColors.green),
              const SizedBox(height: 6),
              Text(slot.time.split('–').first.trim(),
                  style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 13)),
            ],
          ),
        ],
      ),
    );
  }

  Widget _grid(BuildContext context) {
    return GridView.builder(
      shrinkWrap: true,
      physics: const NeverScrollableScrollPhysics(),
      itemCount: _features.length,
      gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
        crossAxisCount: 4,
        mainAxisSpacing: 16,
        crossAxisSpacing: 12,
        childAspectRatio: 0.78,
      ),
      itemBuilder: (_, i) {
        final f = _features[i];
        return GestureDetector(
          onTap: () => _open(context, f.builder()),
          child: Column(
            children: [
              GradientIcon(f.icon, f.gradient, size: 54),
              const SizedBox(height: 8),
              Expanded(
                child: Text(f.label,
                    textAlign: TextAlign.center,
                    maxLines: 2,
                    style: const TextStyle(fontSize: 11.5, fontWeight: FontWeight.w600, height: 1.15)),
              ),
            ],
          ),
        );
      },
    );
  }

  void _open(BuildContext context, Widget page) =>
      Navigator.of(context).push(MaterialPageRoute(builder: (_) => page));

  static String _dm(DateTime d) {
    const m = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
    return '${d.day} ${m[d.month - 1]}';
  }
}

class _Feature {
  final String label;
  final IconData icon;
  final List<Color> gradient;
  final Widget Function() builder;
  _Feature(this.label, this.icon, this.gradient, this.builder);
}
