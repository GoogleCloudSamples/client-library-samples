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

# [START networkconnectivity_v1_internalrangeservice_internalrange_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1

client = networkconnectivity_v1.InternalRangeServiceClient()


def get_internal_range(
    project_id: str, location_id: str, internal_range_id: str
) -> None:
    """Retrieve an internal range resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the internal range.
        internal_range_id: The ID of the internal range to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/internalRanges/{internal_range_id}"
    )

    request = networkconnectivity_v1.GetInternalRangeRequest(
        name=name,
    )

    try:
        response = client.get_internal_range(request=request)
        print(f"Internal range name: {response.name}")
        print(f"IP CIDR range: {response.ip_cidr_range}")
        print(f"Network: {response.network}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get internal range '{internal_range_id}' "
            f"in project '{project_id}' location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1_internalrangeservice_internalrange_get]