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

# [START securesourcemanager_v1_securesourcemanager_issue_update]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.protobuf import field_mask_pb2

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def update_issue(
    project_id: str, location_id: str, repository_id: str, issue_id: str
) -> None:
    """Updates an existing issue in a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located.
        repository_id: The ID of the repository containing the issue.
        issue_id: The server-generated ID of the issue to update.
    """
    issue_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/repositories/{repository_id}/issues/{issue_id}"
    )
    issue = securesourcemanager_v1.Issue(
        name=issue_name,
        body="Updated issue description content.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["body"])

    try:
        operation = client.update_issue(issue=issue, update_mask=update_mask)
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Title: {response.title}")
        print(f"Creation Date: {response.create_time}")
        print(f"Body: {response.body}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update issue for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"issue_id={issue_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issue_update]