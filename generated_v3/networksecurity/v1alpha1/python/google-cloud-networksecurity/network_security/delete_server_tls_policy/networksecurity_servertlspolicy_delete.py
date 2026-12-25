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

# [START networksecurity_v1alpha1_networksecurity_servertlspolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.NetworkSecurityClient()


def delete_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Delete a ServerTlsPolicy resource.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud location where the ServerTlsPolicy is
          defined (for example, 'global' or 'us-central1').
        server_tls_policy_id: The ID of the ServerTlsPolicy to delete (for
          example, 'example-server-tls-policy').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"serverTlsPolicies/{server_tls_policy_id}"
    )

    try:
        operation = client.delete_server_tls_policy(name=name)
        operation.result()
        print(f"Deleted Server TLS policy: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete ServerTlsPolicy "
            f"(project_id={project_id}, location_id={location_id}, "
            f"server_tls_policy_id={server_tls_policy_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END networksecurity_v1alpha1_networksecurity_servertlspolicy_delete]