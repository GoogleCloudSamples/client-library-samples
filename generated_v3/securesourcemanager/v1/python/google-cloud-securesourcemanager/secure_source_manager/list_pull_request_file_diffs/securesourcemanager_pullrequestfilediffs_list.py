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

# [START securesourcemanager_v1_securesourcemanager_pullrequestfilediffs_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def list_pull_request_file_diffs(
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    project_id: str,
) -> None:
    """Lists file diffs for a pull request in Secure Source Manager.

    Args:
        location_id: The Google Cloud region where the repository is located
          (for example, 'us-central1').
        repository_id: The caller-chosen ID of the repository (for example,
          'example-repo').
        pull_request_id: The server-generated ID or number of the pull request
          (for example, '1').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/pullRequests/{pull_request_id}"
    )

    request = securesourcemanager_v1.ListPullRequestFileDiffsRequest(
        name=name,
    )

    try:
        response = client.list_pull_request_file_diffs(request=request)
        for file_diff in response:
            print(f"File diff: {file_diff}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list pull request file diffs for "
            f"project_id={project_id}, location_id={location_id}, "
            f"repository_id={repository_id}, pull_request_id={pull_request_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_pullrequestfilediffs_list]