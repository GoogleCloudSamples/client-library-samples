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

# [START accessapproval_v1_accessapproval_accessapprovalsettings_delete]
import sys

import google.api_core.exceptions
import google.api_core.retry
from google.cloud import accessapproval_v1

client = accessapproval_v1.AccessApprovalClient()


def delete_access_approval_settings(project_id: str) -> None:
    """Deletes Access Approval settings for a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/accessApprovalSettings"
    retry_policy = google.api_core.retry.Retry(
        predicate=google.api_core.retry.if_exception_type(
            google.api_core.exceptions.FailedPrecondition,
            google.api_core.exceptions.ServiceUnavailable,
            google.api_core.exceptions.DeadlineExceeded,
        ),
        initial=1.0,
        maximum=10.0,
        multiplier=2.0,
        deadline=60.0,
    )

    try:
        client.delete_access_approval_settings(name=name, retry=retry_policy)
        print(f"Deleted Access Approval settings for: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete Access Approval settings for project_id={project_id}, name={name}: {e}",
            file=sys.stderr,
        )
        raise


# [END accessapproval_v1_accessapproval_accessapprovalsettings_delete]