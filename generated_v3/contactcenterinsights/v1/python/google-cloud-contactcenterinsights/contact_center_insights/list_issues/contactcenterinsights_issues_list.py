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

# [START contactcenterinsights_v1_contactcenterinsights_issues_list]
import sys

from google.api_core import exceptions
from google.cloud import contact_center_insights_v1


def list_issues(project_id: str, location_id: str, issue_model_id: str) -> None:
    """Lists issues for a Contact Center Insights issue model.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location identifier (for
          example, "us-central1").
        issue_model_id: The server-generated ID of the Contact Center Insights
          issue model.
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()
    parent = client.issue_model_path(project_id, location_id, issue_model_id)

    try:
        response = client.list_issues(parent=parent)
        print(f"Issues count: {len(response.issues)}")
        for issue in response.issues:
            issue_id = issue.name.split("/")[-1]
            print(f"Create time: {issue.create_time}")
            print(f"Display description: {issue.display_description}")
            print(f"Display name: {issue.display_name}")
            print(f"Issue ID: {issue_id}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list issues for project_id={project_id} "
            f"location_id={location_id} issue_model_id={issue_model_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_issues_list]