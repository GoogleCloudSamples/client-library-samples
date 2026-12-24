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

# [START accessapproval_v1_accessapproval_approvalrequests_list]
import sys

import google.api_core.exceptions
from google.cloud import accessapproval_v1


def list_approval_requests(project_id: str) -> None:
    """Lists Access Approval requests for a project.

    Args:
        project_id: The Google Cloud project ID to list approval requests for.
    """
    client = accessapproval_v1.AccessApprovalClient()
    parent = f"projects/{project_id}"
    request = accessapproval_v1.ListApprovalRequestsMessage(parent=parent)

    try:
        response = client.list_approval_requests(request=request)
        has_requests = False
        for approval_request in response:
            has_requests = True
            print(f"Approval request name: {approval_request.name}")
            print(
                f"Requested resource: {approval_request.requested_resource_name}"
            )
        if not has_requests:
            print(f"No approval requests found for project {project_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            "Error: Check that the caller has sufficient permissions to view"
            f" approval requests: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListApprovalRequests request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END accessapproval_v1_accessapproval_approvalrequests_list]