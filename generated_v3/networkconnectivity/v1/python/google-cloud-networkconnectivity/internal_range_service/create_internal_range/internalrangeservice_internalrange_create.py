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

# [START networkconnectivity_v1_internalrangeservice_internalrange_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1


def create_internal_range(
    project_id: str, location_id: str, internal_range_id: str
) -> None:
    """Creates an internal range in a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        internal_range_id: The client-assigned identifier for the internal range.
    """
    client = networkconnectivity_v1.InternalRangeServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    internal_range = networkconnectivity_v1.InternalRange(
        network=f"projects/{project_id}/locations/global/networks/default",
        usage=networkconnectivity_v1.InternalRange.Usage.FOR_VPC,
        peering=networkconnectivity_v1.InternalRange.Peering.FOR_SELF,
        prefix_length=24,
    )

    try:
        operation = client.create_internal_range(
            parent=parent,
            internal_range_id=internal_range_id,
            internal_range=internal_range,
        )
        response = operation.result()
        print(f"Created internal range: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"IP CIDR range: {response.ip_cidr_range}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_internal_range failed for project={project_id} "
            f"location={location_id} internal_range_id={internal_range_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END networkconnectivity_v1_internalrangeservice_internalrange_create]