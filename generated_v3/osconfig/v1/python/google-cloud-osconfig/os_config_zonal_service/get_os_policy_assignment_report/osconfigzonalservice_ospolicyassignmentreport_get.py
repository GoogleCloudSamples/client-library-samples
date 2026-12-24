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

# [START osconfig_v1_osconfigzonalservice_ospolicyassignmentreport_get]
import sys

import google.api_core.exceptions
from google.cloud import osconfig_v1

client = osconfig_v1.OsConfigZonalServiceClient()


def get_os_policy_assignment_report(
    project_id: str,
    location_id: str,
    instance_id: str,
    os_policy_assignment_id: str,
) -> None:
    """Retrieve an OS policy assignment report for a Compute Engine VM instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone where the VM instance resides.
        instance_id: The Compute Engine VM instance name or numeric ID.
        os_policy_assignment_id: The ID of the OS policy assignment.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/instances/"
        f"{instance_id}/osPolicyAssignments/{os_policy_assignment_id}/report"
    )

    request = osconfig_v1.GetOSPolicyAssignmentReportRequest(name=name)

    try:
        response = client.get_os_policy_assignment_report(request=request)
        print(f"Report name: {response.name}")
        print(f"Instance: {response.instance}")
        print(f"Last run ID: {response.last_run_id}")
        print(f"OS policy assignment: {response.os_policy_assignment}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get OS policy assignment report for "
            f"project_id={project_id}, location={location_id}, "
            f"instance_id={instance_id}, "
            f"os_policy_assignment_id={os_policy_assignment_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END osconfig_v1_osconfigzonalservice_ospolicyassignmentreport_get]