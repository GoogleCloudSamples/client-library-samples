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

# [START dataform_v1beta1_dataform_checkout_workspace_branch]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def checkout_workspace_branch(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    branch: str,
) -> None:
    """Check out a Git branch in a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
        branch: The name of the branch in the Git repository to check out.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1beta1.CheckoutWorkspaceBranchRequest(
        name=name,
        branch=branch,
    )

    try:
        client.checkout_workspace_branch(request=request)
        print(f"Checked out branch '{branch}' in workspace '{workspace_id}'.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CheckoutWorkspaceBranch request failed for workspace {workspace_id} "
            f"in repository {repository_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_checkout_workspace_branch]