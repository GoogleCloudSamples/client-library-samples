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

# [START networkservices_v1_depservice_authzextension_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.DepServiceClient()


def get_authz_extension(
    project_id: str, location_id: str, authz_extension_id: str
) -> None:
    """Retrieves an AuthzExtension resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        authz_extension_id: The ID of the existing AuthzExtension to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/authzExtensions/{authz_extension_id}"

    try:
        response = client.get_authz_extension(name=name)
        print(f"Authority: {response.authority}")
        print(f"Create time: {response.create_time}")
        print(f"Name: {response.name}")
        print(f"Service: {response.service}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get AuthzExtension '{authz_extension_id}' in "
            f"project '{project_id}', location '{location_id}': {err}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_depservice_authzextension_get]