# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START monitoring_v3_notificationchannelservice_notificationchannel_create]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.NotificationChannelServiceClient()


def create_notification_channel(project_id: str) -> None:
    """Creates a notification channel in Cloud Monitoring.

    Args:
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}"
    notification_channel = monitoring_v3.NotificationChannel(
        type_="email",
        display_name="Operations Alert Team",
        description="Notification channel for operational alert emails.",
        labels={"email_address": "alerts@example.com"},
    )

    try:
        response = client.create_notification_channel(
            name=name,
            notification_channel=notification_channel,
        )
        print(f"Created notification channel: {response.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"Error: Verify that the notification channel does not already exist: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateNotificationChannel request failed for project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END monitoring_v3_notificationchannelservice_notificationchannel_create]