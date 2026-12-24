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

# [START networksecurity_v1alpha1_sserealmservice_partnersserealms_list]
import sys

from google.api_core import exceptions
from google.cloud import network_security_v1alpha1


def list_partner_sse_realms(project_id: str, location_id: str) -> None:
    """Lists partner SSE realms in a designated project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID or region.
    """
    client = network_security_v1alpha1.SSERealmServiceClient()

    # Partner SSE realms are supported only in the global location.
    if location_id != "global":
        location_id = "global"

    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_security_v1alpha1.ListPartnerSSERealmsRequest(
        parent=parent,
    )

    try:
        response = client.list_partner_sse_realms(request=request)
        realm_count = 0
        for realm in response:
            print(f"Partner SSE Realm: {realm.name}")
            realm_count += 1
        if realm_count == 0:
            print(f"No partner SSE realms found in {parent}.")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPartnerSSERealms request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1alpha1_sserealmservice_partnersserealms_list]