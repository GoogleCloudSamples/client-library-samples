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

# [START apihub_v1_hostprojectregistrationservice_hostprojectregistration_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.HostProjectRegistrationServiceClient(transport="rest")


def get_host_project_registration(
    project_id: str, location_id: str, host_project_registration_id: str
) -> None:
    """Retrieves details of an existing host project registration from API Hub.

    Args:
        project_id: The Google Cloud project ID hosting the API Hub instance
          (for example, 'example-project-id').
        location_id: The Google Cloud region of the API Hub instance (for
          example, 'us-central1').
        host_project_registration_id: The identifier of the host project
          registration to retrieve (for example, 'example-host-project-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/hostProjectRegistrations/{host_project_registration_id}"

    try:
        response = client.get_host_project_registration(name=name)
        print(f"Resource name: {response.name}")
        print(f"Google Cloud project: {response.gcp_project}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve host project registration "
            f"(project_id={project_id}, location_id={location_id}, "
            f"host_project_registration_id={host_project_registration_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_hostprojectregistrationservice_hostprojectregistration_get]