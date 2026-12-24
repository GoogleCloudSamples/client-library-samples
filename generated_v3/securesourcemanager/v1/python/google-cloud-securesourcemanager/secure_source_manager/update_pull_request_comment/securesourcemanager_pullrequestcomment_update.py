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

# [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_update]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.protobuf import field_mask_pb2


def update_pull_request_comment(
    project_id: str,
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    comment_id: str,
) -> None:
    """Updates a pull request comment in Secure Source Manager.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The GCP region for the Secure Source Manager repository.
        repository_id: The ID of the repository.
        pull_request_id: The server-generated ID of the pull request.
        comment_id: The server-generated ID of the pull request comment.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    comment_name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/pullRequests/{pull_request_id}/pullRequestComments/{comment_id}"
    )

    pull_request_comment = securesourcemanager_v1.PullRequestComment(
        name=comment_name,
        comment=securesourcemanager_v1.PullRequestComment.Comment(
            body="Updated comment text."
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["comment.body"])

    try:
        operation = client.update_pull_request_comment(
            pull_request_comment=pull_request_comment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        if response.comment:
            print(f"Body: {response.comment.body}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update pull request comment {comment_id} in "
            f"project {project_id}, location {location_id}, repository {repository_id}, "
            f"pull request {pull_request_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_update]