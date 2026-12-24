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

# [START networksecurity_v1beta1_networksecurity_servertlspolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1beta1

client = network_security_v1beta1.NetworkSecurityClient()


def delete_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Deletes a ServerTlsPolicy resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the ServerTlsPolicy.
        server_tls_policy_id: The ID of the ServerTlsPolicy to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/serverTlsPolicies/{server_tls_policy_id}"

    try:
        operation = client.delete_server_tls_policy(name=name)
        operation.result()
        print(f"Deleted ServerTlsPolicy: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteServerTlsPolicy request failed for server_tls_policy "
            f"{server_tls_policy_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1beta1_networksecurity_servertlspolicy_delete]