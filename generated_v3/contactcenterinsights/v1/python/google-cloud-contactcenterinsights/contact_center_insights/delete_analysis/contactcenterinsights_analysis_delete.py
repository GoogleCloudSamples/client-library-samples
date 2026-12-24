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

# [START contactcenterinsights_v1_contactcenterinsights_analysis_delete]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def delete_analysis(project_id: str, location_id: str, conversation_id: str, analysis_id: str) -> None:
    """Deletes an analysis resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        conversation_id: The ID of the parent conversation. This can be caller-specified or server-generated when created.
        analysis_id: The server-generated ID of the analysis to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}/analyses/{analysis_id}"

    try:
        client.delete_analysis(name=name)
        print(f"Deleted analysis: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete analysis {analysis_id} in conversation {conversation_id} "
            f"for project {project_id} in location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_analysis_delete]