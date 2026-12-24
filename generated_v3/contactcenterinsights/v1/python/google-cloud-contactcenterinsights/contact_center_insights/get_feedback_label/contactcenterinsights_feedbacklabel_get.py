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

# [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def get_feedback_label(
    project_id: str,
    location_id: str,
    conversation_id: str,
    feedback_label_id: str,
) -> None:
    """Retrieve a feedback label for a conversation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
        conversation_id: The ID of the conversation containing the feedback label.
        feedback_label_id: The ID of the feedback label to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/conversations/"
        f"{conversation_id}/feedbackLabels/{feedback_label_id}"
    )

    request = contact_center_insights_v1.GetFeedbackLabelRequest(name=name)

    try:
        response = client.get_feedback_label(request=request)
        print(f"Feedback label name: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Labeled resource: {response.labeled_resource}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get feedback label '{feedback_label_id}' "
            f"for conversation '{conversation_id}' in project '{project_id}' "
            f"and location '{location_id}': {err}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]