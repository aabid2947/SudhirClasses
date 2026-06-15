import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class ForumScreen extends StatelessWidget {
  const ForumScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return FeatureScaffold(
      title: 'Discussion Forum',
      floatingActionButton: FloatingActionButton(
        onPressed: () => demoToast(context, 'Compose a new post'),
        backgroundColor: AppColors.primary,
        child: const Icon(Icons.edit_outlined, color: Colors.white),
      ),
      body: ListView.separated(
        padding: const EdgeInsets.fromLTRB(20, 12, 20, 90),
        itemCount: Mock.forum.length,
        separatorBuilder: (_, __) => const SizedBox(height: 12),
        itemBuilder: (_, i) {
          final p = Mock.forum[i];
          final isFaculty = p.role == 'Faculty';
          return SoftCard(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  children: [
                    Avatar(p.author.split(' ').map((e) => e[0]).take(2).join(),
                        size: 40,
                        gradient: isFaculty ? AppColors.violetGradient : AppColors.tealGradient),
                    const SizedBox(width: 12),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Row(
                            children: [
                              Text(p.author, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14)),
                              const SizedBox(width: 8),
                              StatusPill(p.role, isFaculty ? AppColors.violet : AppColors.teal),
                            ],
                          ),
                          const SizedBox(height: 2),
                          Text(p.time, style: const TextStyle(color: AppColors.inkSoft, fontSize: 11.5)),
                        ],
                      ),
                    ),
                  ],
                ),
                const SizedBox(height: 12),
                Text(p.message, style: const TextStyle(fontSize: 14, height: 1.4)),
                const SizedBox(height: 14),
                Row(
                  children: [
                    _action(Icons.favorite_border, '${p.likes}'),
                    const SizedBox(width: 20),
                    _action(Icons.chat_bubble_outline, '${p.replies}'),
                    const Spacer(),
                    const Icon(Icons.share_outlined, size: 18, color: AppColors.inkSoft),
                  ],
                ),
              ],
            ),
          );
        },
      ),
    );
  }

  Widget _action(IconData icon, String count) => Row(
        children: [
          Icon(icon, size: 18, color: AppColors.inkSoft),
          const SizedBox(width: 6),
          Text(count, style: const TextStyle(color: AppColors.inkSoft, fontSize: 13, fontWeight: FontWeight.w600)),
        ],
      );
}
