import 'package:flutter/material.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';
import '../login_screen.dart';

class DataManagementScreen extends StatelessWidget {
  const DataManagementScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      children: [
        Text('Manage',
            style: Theme.of(context).textTheme.headlineSmall?.copyWith(fontWeight: FontWeight.w800)),
        const SizedBox(height: 18),
        _group('Data Management', [
          (Icons.people_alt_outlined, 'Students', 'Add, edit & promote students'),
          (Icons.badge_outlined, 'Staff', 'Manage faculty & roles'),
          (Icons.receipt_long_outlined, 'Fees & Receipts', 'Plans, dues & collections'),
          (Icons.event_note_outlined, 'Timetable', 'Class & exam scheduling'),
        ]),
        const SizedBox(height: 16),
        _group('Communication', [
          (Icons.campaign_outlined, 'Broadcast', 'Push notices to students'),
          (Icons.forum_outlined, 'Forum Moderation', 'Manage discussion posts'),
          (Icons.support_agent_outlined, 'Counsellors', 'Assign enquiry follow-ups'),
        ]),
        const SizedBox(height: 16),
        _group('Reports', [
          (Icons.fact_check_outlined, 'Attendance Report', 'Class-wise summaries'),
          (Icons.bar_chart_outlined, 'Performance Report', 'Test & exam analytics'),
          (Icons.account_balance_wallet_outlined, 'Expense Entries', 'Track institute expenses'),
        ]),
        const SizedBox(height: 24),
        SizedBox(
          width: double.infinity,
          child: OutlinedButton.icon(
            onPressed: () => Navigator.of(context).pushAndRemoveUntil(
              MaterialPageRoute(builder: (_) => const LoginScreen()),
              (_) => false,
            ),
            style: OutlinedButton.styleFrom(
              foregroundColor: AppColors.accent,
              side: const BorderSide(color: AppColors.accent),
              padding: const EdgeInsets.symmetric(vertical: 15),
              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
            ),
            icon: const Icon(Icons.logout_rounded),
            label: const Text('Log out', style: TextStyle(fontWeight: FontWeight.w700)),
          ),
        ),
      ],
    );
  }

  Widget _group(String title, List<(IconData, String, String)> items) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        SectionHeader(title),
        SoftCard(
          padding: const EdgeInsets.symmetric(vertical: 4),
          child: Column(
            children: [
              for (int i = 0; i < items.length; i++) ...[
                Builder(builder: (context) {
                  final it = items[i];
                  return ListTile(
                    onTap: () => demoToast(context),
                    leading: Container(
                      width: 42,
                      height: 42,
                      decoration: BoxDecoration(
                          color: AppColors.primarySoft, borderRadius: BorderRadius.circular(12)),
                      child: Icon(it.$1, color: AppColors.primary, size: 22),
                    ),
                    title: Text(it.$2, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                    subtitle: Text(it.$3, style: const TextStyle(fontSize: 12, color: AppColors.inkSoft)),
                    trailing: const Icon(Icons.chevron_right, color: AppColors.inkSoft),
                  );
                }),
                if (i != items.length - 1) const Divider(height: 1, indent: 70, endIndent: 16),
              ],
            ],
          ),
        ),
      ],
    );
  }
}
