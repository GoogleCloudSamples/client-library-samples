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

# [START securesourcemanager_v1_securesourcemanager_issuecomment_update]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.protobuf import field_mask_pb2


def update_issue_comment(
    project_id: str,
    location_id: str,
    repository_id: str,
    issue_id: str,
    issue_comment_id: str,
) -> None:
    """Update an issue comment in a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the instance and repository are located.
        repository_id: The ID of the repository containing the issue.
        issue_id: The server-generated ID of the issue containing the comment.
        issue_comment_id: The server-generated ID of the issue comment to update.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    issue_comment = securesourcemanager_v1.IssueComment(
        name=(
            f"projects/{project_id}/locations/{location_id}/repositories/"
            f"{repository_id}/issues/{issue_id}/issueComments/{issue_comment_id}"
        ),
        body="Updated comment text.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["body"])

    try:
        operation = client.update_issue_comment(
            issue_comment=issue_comment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated issue comment: {response.name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to update issue comment for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"issue_id={issue_id}, issue_comment_id={issue_comment_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issuecomment_update]