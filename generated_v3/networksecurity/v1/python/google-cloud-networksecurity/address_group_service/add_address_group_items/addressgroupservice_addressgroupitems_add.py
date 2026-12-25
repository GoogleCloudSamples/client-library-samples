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

# [START networksecurity_v1_addressgroupservice_add_address_group_items]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.AddressGroupServiceClient()


def add_address_group_items(
    project_id: str, location_id: str, address_group_id: str
) -> None:
    """Use the add_address_group_items method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the address group, such as 'global' or a regional location.
        address_group_id: The ID of the address group to add items to.
    """
    items = ["10.0.0.0/24"]
    address_group = (
        f"projects/{project_id}/locations/{location_id}/"
        f"addressGroups/{address_group_id}"
    )

    request = network_security_v1.AddAddressGroupItemsRequest(
        address_group=address_group,
        items=items,
    )

    try:
        operation = client.add_address_group_items(request=request)
        response = operation.result()
        print(f"Added items to address group: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the address group exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddAddressGroupItems request failed for address group "
            f"{address_group_id} at location {location_id} in project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_addressgroupservice_add_address_group_items]