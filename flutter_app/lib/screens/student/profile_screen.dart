import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';
import '../login_screen.dart';
import 'about_screen.dart';

class ProfileScreen extends StatelessWidget {
  const ProfileScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final u = Mock.student;
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 20, 20, 28),
      children: [
        Center(
          child: Column(
            children: [
              const Avatar('AS', size: 84),
              const SizedBox(height: 14),
              Text(u.name, style: const TextStyle(fontSize: 20, fontWeight: FontWeight.w800)),
              const SizedBox(height: 4),
              Text(u.subtitle, style: const TextStyle(color: AppColors.inkSoft, fontSize: 13)),
              const SizedBox(height: 6),
              StatusPill('Roll No. 01 · ID SC2026', AppColors.primary),
            ],
          ),
        ),
        const SizedBox(height: 24),
        SoftCard(
          padding: const EdgeInsets.symmetric(vertical: 4),
          child: Column(
            children: [
              _tile(context, Icons.person_outline, 'Edit profile'),
              _div(),
              _tile(context, Icons.lock_outline, 'Change password'),
              _div(),
              _tile(context, Icons.co_present_outlined, 'Faculty portal'),
              _div(),
              _tile(context, Icons.support_agent_outlined, 'Contact us'),
            ],
          ),
        ),
        const SizedBox(height: 16),
        SoftCard(
          padding: const EdgeInsets.symmetric(vertical: 4),
          child: Column(
            children: [
              _tile(context, Icons.info_outline, 'About institute',
                  onTap: () => Navigator.of(context).push(
                      MaterialPageRoute(builder: (_) => const AboutScreen()))),
              _div(),
              _tile(context, Icons.help_outline, 'About app & help'),
              _div(),
              _tile(context, Icons.notifications_none, 'Notification settings'),
            ],
          ),
        ),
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

  Widget _tile(BuildContext context, IconData icon, String label, {VoidCallback? onTap}) {
    return ListTile(
      onTap: onTap ?? () => demoToast(context),
      leading: Icon(icon, color: AppColors.primary),
      title: Text(label, style: const TextStyle(fontWeight: FontWeight.w600, fontSize: 14.5)),
      trailing: const Icon(Icons.chevron_right, color: AppColors.inkSoft),
    );
  }

  Widget _div() => const Divider(height: 1, indent: 56, endIndent: 16);
}
