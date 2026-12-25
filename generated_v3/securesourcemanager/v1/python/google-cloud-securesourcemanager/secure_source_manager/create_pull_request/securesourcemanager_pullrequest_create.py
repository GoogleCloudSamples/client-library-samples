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

# [START securesourcemanager_v1_securesourcemanager_pullrequest_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

def create_pull_request(
    location_id: str, repository_id: str, project_id: str
) -> None:
    """Create a pull request in a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the repository is located
          (for example, 'us-central1').
        repository_id: The ID of the repository where the pull request is created.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )
    pull_request = securesourcemanager_v1.PullRequest(
        title="Initial pull request",
        body="A pull request containing initial feature changes.",
        base=securesourcemanager_v1.PullRequest.Branch(ref="main"),
        head=securesourcemanager_v1.PullRequest.Branch(ref="feature-branch"),
    )

    try:
        operation = client.create_pull_request(
            parent=parent,
            pull_request=pull_request,
        )
        response = operation.result()
        print(f"Pull request created: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create pull request in project={project_id} "
            f"location={location_id} repository={repository_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_pullrequest_create]