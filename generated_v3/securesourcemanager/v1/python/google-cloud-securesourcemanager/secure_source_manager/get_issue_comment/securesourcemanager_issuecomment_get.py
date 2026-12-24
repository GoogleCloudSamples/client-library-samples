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

# [START securesourcemanager_v1_securesourcemanager_issuecomment_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_issue_comment(
    project_id: str,
    location_id: str,
    repository_id: str,
    issue_id: str,
    comment_id: str,
) -> None:
    """Retrieves an issue comment from a repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Secure Source Manager
            instance and repository reside (for example, 'us-central1').
        repository_id: The caller-specified ID of the repository.
        issue_id: The server-generated ID of the issue, read from an existing
            Issue resource.
        comment_id: The server-generated ID of the issue comment, read from an
            existing IssueComment resource.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/issues/{issue_id}/issueComments/{comment_id}"
    )

    request = securesourcemanager_v1.GetIssueCommentRequest(name=name)

    try:
        response = client.get_issue_comment(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Body: {response.body}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve issue comment for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"issue_id={issue_id}, comment_id={comment_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_issuecomment_get]