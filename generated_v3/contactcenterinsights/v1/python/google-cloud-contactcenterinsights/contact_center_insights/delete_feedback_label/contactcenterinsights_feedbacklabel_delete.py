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

# [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def delete_feedback_label(
    project_id: str,
    location_id: str,
    conversation_id: str,
    feedback_label_id: str,
) -> None:
    """Deletes a feedback label from a conversation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        conversation_id: The ID of the parent conversation.
        feedback_label_id: The ID of the feedback label to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"conversations/{conversation_id}/feedbackLabels/{feedback_label_id}"
    )

    try:
        client.delete_feedback_label(name=name)
        print(f"Deleted feedback label: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: feedback label not found (project_id={project_id}, "
            f"location_id={location_id}, conversation_id={conversation_id}, "
            f"feedback_label_id={feedback_label_id}): {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete feedback label (project_id={project_id}, "
            f"location_id={location_id}, conversation_id={conversation_id}, "
            f"feedback_label_id={feedback_label_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]