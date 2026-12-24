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

# [START contactcenterinsights_v1_contactcenterinsights_issuemodel_create]
import sys

from google.api_core import exceptions
from google.cloud import contact_center_insights_v1


def create_issue_model(project_id: str, location_id: str) -> None:
    """Create an issue model.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    issue_model = contact_center_insights_v1.IssueModel(
        display_name="example-issue-model",
        model_type=contact_center_insights_v1.IssueModel.ModelType.TYPE_V2,
    )

    try:
        operation = client.create_issue_model(
            parent=parent, issue_model=issue_model
        )
        response = operation.result(timeout=3600)
        print(f"Created issue model: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Model type: {response.model_type.name}")
        print(f"State: {response.state.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create issue model in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END contactcenterinsights_v1_contactcenterinsights_issuemodel_create]