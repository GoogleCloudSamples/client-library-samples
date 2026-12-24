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

# [START networksecurity_v1alpha1_sserealmservice_sacrealm_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.SSERealmServiceClient()


def delete_sac_realm(project_id: str, sac_realm_id: str, location_id: str) -> None:
    """Deletes a SAC realm resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        sac_realm_id: The ID of the SAC realm to delete.
        location_id: The Google Cloud location (use 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/sacRealms/{sac_realm_id}"

    try:
        operation = client.delete_sac_realm(name=name)
        operation.result()
        print(f"Deleted SAC realm: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteSACRealm request failed for SAC realm {sac_realm_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1alpha1_sserealmservice_sacrealm_delete]