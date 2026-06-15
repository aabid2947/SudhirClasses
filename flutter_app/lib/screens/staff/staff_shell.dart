import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';
import '../login_screen.dart';
import 'mark_attendance_screen.dart';
import 'staff_timetable_screen.dart';
import 'homework_remark_screen.dart';

class StaffShell extends StatelessWidget {
  const StaffShell({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(bottom: false, child: const _StaffHome()),
    );
  }
}

class _StaffHome extends StatelessWidget {
  const _StaffHome();

  @override
  Widget build(BuildContext context) {
    final u = Mock.staff;
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      children: [
        Row(
          children: [
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text('Welcome,', style: TextStyle(color: AppColors.inkSoft, fontSize: 14)),
                  const SizedBox(height: 2),
                  Text(u.name, style: const TextStyle(fontSize: 23, fontWeight: FontWeight.w800)),
                  const SizedBox(height: 2),
                  Text(u.subtitle, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                ],
              ),
            ),
            PopupMenuButton<int>(
              onSelected: (_) => Navigator.of(context).pushAndRemoveUntil(
                MaterialPageRoute(builder: (_) => const LoginScreen()),
                (_) => false,
              ),
              itemBuilder: (_) => const [PopupMenuItem(value: 0, child: Text('Log out'))],
              child: const Avatar('MJ', size: 52, gradient: AppColors.violetGradient),
            ),
          ],
        ),
        const SizedBox(height: 20),
        Row(
          children: [
            Expanded(child: _stat('Classes today', '4', Icons.class_outlined, AppColors.violetGradient)),
            const SizedBox(width: 12),
            Expanded(child: _stat('Students', '118', Icons.groups_2_outlined, AppColors.tealGradient)),
          ],
        ),
        const SizedBox(height: 12),
        Row(
          children: [
            Expanded(child: _stat('Avg. attendance', '92%', Icons.fact_check_outlined, AppColors.heroGradient)),
            const SizedBox(width: 12),
            Expanded(child: _stat('Pending reviews', '7', Icons.rate_review_outlined, AppColors.coralGradient)),
          ],
        ),
        const SizedBox(height: 8),
        const SectionHeader('Faculty tools'),
        _tool(context, 'Mark Attendance', 'Record today\'s class attendance',
            Icons.fact_check_outlined, AppColors.tealGradient, () => const MarkAttendanceScreen()),
        const SizedBox(height: 12),
        _tool(context, 'My Timetable', 'View your teaching schedule',
            Icons.schedule_outlined, AppColors.heroGradient, () => const StaffTimetableScreen()),
        const SizedBox(height: 12),
        _tool(context, 'Homework & Remarks', 'Assign work and review submissions',
            Icons.rate_review_outlined, AppColors.violetGradient, () => const HomeworkRemarkScreen()),
        const SizedBox(height: 12),
        _tool(context, 'Broadcast Message', 'Send a notice to your classes',
            Icons.campaign_outlined, AppColors.coralGradient, null),
        const SizedBox(height: 8),
        const SectionHeader('Today\'s schedule'),
        ...Mock.staffSchedule().map((s) => Padding(
              padding: const EdgeInsets.only(bottom: 12),
              child: SoftCard(
                child: Row(
                  children: [
                    Container(width: 4, height: 40, decoration: BoxDecoration(color: s.color, borderRadius: BorderRadius.circular(4))),
                    const SizedBox(width: 14),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(s.subject, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                          const SizedBox(height: 3),
                          Text('${s.teacher} · ${s.room}', style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                        ],
                      ),
                    ),
                    Text(s.time.split('–').first.trim(), style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 12.5)),
                  ],
                ),
              ),
            )),
      ],
    );
  }

  Widget _stat(String label, String value, IconData icon, List<Color> g) => Container(
        padding: const EdgeInsets.all(16),
        decoration: BoxDecoration(
          gradient: LinearGradient(colors: g, begin: Alignment.topLeft, end: Alignment.bottomRight),
          borderRadius: BorderRadius.circular(20),
          boxShadow: [BoxShadow(color: g.last.withOpacity(0.3), blurRadius: 14, offset: const Offset(0, 8))],
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Icon(icon, color: Colors.white, size: 22),
            const SizedBox(height: 16),
            Text(value, style: const TextStyle(color: Colors.white, fontSize: 22, fontWeight: FontWeight.w800)),
            Text(label, style: TextStyle(color: Colors.white.withOpacity(0.9), fontSize: 12)),
          ],
        ),
      );

  Widget _tool(BuildContext context, String title, String subtitle, IconData icon,
      List<Color> g, Widget Function()? builder) {
    return SoftCard(
      onTap: builder == null ? () => demoToast(context) : () => Navigator.of(context).push(MaterialPageRoute(builder: (_) => builder())),
      child: Row(
        children: [
          GradientIcon(icon, g, size: 50),
          const SizedBox(width: 14),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(title, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 15)),
                const SizedBox(height: 3),
                Text(subtitle, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
              ],
            ),
          ),
          const Icon(Icons.chevron_right, color: AppColors.inkSoft),
        ],
      ),
    );
  }
}
