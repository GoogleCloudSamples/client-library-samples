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

# [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_pull_request_comment(
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    project_id: str,
) -> None:
    """Creates a comment on a pull request.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager
          instance and repository reside (for example, 'us-central1').
        repository_id: The ID of the repository (for example, 'example-repo').
        pull_request_id: The server-generated ID or number of the pull request
          (for example, '1').
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/pullRequests/{pull_request_id}"
    )
    pull_request_comment = securesourcemanager_v1.PullRequestComment(
        comment=securesourcemanager_v1.PullRequestComment.Comment(
            body="LGTM!",
        )
    )

    try:
        operation = client.create_pull_request_comment(
            parent=parent,
            pull_request_comment=pull_request_comment,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Comment Body: {response.comment.body}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create pull request comment for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"pull_request_id={pull_request_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_create]