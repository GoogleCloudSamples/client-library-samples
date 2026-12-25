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

# [START networksecurity_v1_sserealmservice_sacrealm_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.SSERealmServiceClient()


def get_sac_realm(project_id: str, sac_realm_id: str, location_id: str) -> None:
    """Gets a Secure Access Connect (SAC) realm.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        sac_realm_id: The ID of the SAC realm (for example, 'example-sac-realm').
        location_id: The Google Cloud location for the SAC realm (for example, 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/sacRealms/{sac_realm_id}"

    try:
        response = client.get_sac_realm(name=name)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Security Service: {response.security_service.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get SAC realm {sac_realm_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_sserealmservice_sacrealm_get]