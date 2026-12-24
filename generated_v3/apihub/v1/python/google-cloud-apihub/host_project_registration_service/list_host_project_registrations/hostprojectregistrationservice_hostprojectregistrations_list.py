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

# [START apihub_v1_hostprojectregistrationservice_hostprojectregistrations_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.HostProjectRegistrationServiceClient(transport="rest")


def list_host_project_registrations(project_id: str, location_id: str) -> None:
    """Lists host project registrations in a Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID hosting the API Hub instance.
        location_id: The Google Cloud region where the API Hub instance is
          provisioned (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.ListHostProjectRegistrationsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_host_project_registrations(request=request)
        for host_project_registration in page_result:
            print(f"Host Project Registration: {host_project_registration.name}")
            print(f"Creation Time: {host_project_registration.create_time}")
            print(f"Google Cloud Project: {host_project_registration.gcp_project}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list host project registrations for project '{project_id}' in '{location_id}': {exc}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_hostprojectregistrationservice_hostprojectregistrations_list]