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

# [START contactcenterinsights_v1_contactcenterinsights_issuemodel_get]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def get_issue_model(project_id: str, location_id: str, issue_model_id: str) -> None:
    """Retrieves an existing issue model.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        issue_model_id: The server-generated ID of the issue model.
    """
    name = f"projects/{project_id}/locations/{location_id}/issueModels/{issue_model_id}"

    request = contact_center_insights_v1.GetIssueModelRequest(
        name=name,
    )

    try:
        response = client.get_issue_model(request=request)
        print(f"Issue model name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: get_issue_model failed for project_id={project_id} "
            f"location_id={location_id} issue_model_id={issue_model_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_issuemodel_get]