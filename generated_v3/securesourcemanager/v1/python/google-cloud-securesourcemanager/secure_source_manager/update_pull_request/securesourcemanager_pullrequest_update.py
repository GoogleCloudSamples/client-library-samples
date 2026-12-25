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

# [START securesourcemanager_v1_securesourcemanager_pullrequest_update]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.protobuf import field_mask_pb2


def update_pull_request(
    project_id: str, location_id: str, repository_id: str, pull_request_id: str
) -> None:
    """Updates a pull request in Secure Source Manager.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Secure Source Manager repository.
        repository_id: The ID of the repository containing the pull request.
        pull_request_id: The server-generated ID of the pull request to update.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    pull_request_name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/pullRequests/{pull_request_id}"
    )

    pull_request = securesourcemanager_v1.PullRequest(
        name=pull_request_name,
        body="Updated description for the pull request.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["body"])

    try:
        operation = client.update_pull_request(
            pull_request=pull_request,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated pull request: {response.name}")
        print(f"Title: {response.title}")
        print(f"Create Time: {response.create_time}")
        print(f"Body: {response.body}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update pull request {pull_request_id} in "
            f"project {project_id}, location {location_id}, repository {repository_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_pullrequest_update]