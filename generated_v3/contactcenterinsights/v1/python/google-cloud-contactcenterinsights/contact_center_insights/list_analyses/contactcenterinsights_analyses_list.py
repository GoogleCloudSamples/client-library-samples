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

# [START contactcenterinsights_v1_contactcenterinsights_analyses_list]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def list_analyses(project_id: str, location_id: str, conversation_id: str) -> None:
    """List analyses for an existing conversation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the conversation is stored (for example, 'us-central1').
        conversation_id: The ID of the conversation whose analyses are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}"

    try:
        analyses = client.list_analyses(parent=parent)
        for analysis in analyses:
            print(f"Analysis name: {analysis.name}")
            print(f"Create time: {analysis.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list analyses for project_id={project_id}, "
            f"location_id={location_id}, conversation_id={conversation_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_analyses_list]