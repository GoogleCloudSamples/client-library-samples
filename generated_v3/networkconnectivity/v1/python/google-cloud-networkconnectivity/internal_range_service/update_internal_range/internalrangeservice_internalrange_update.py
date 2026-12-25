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

# [START networkconnectivity_v1_internalrangeservice_internalrange_update]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1
from google.protobuf import field_mask_pb2

client = networkconnectivity_v1.InternalRangeServiceClient()


def update_internal_range(
    project_id: str, location_id: str, internal_range_id: str
) -> None:
    """Use the update_internal_range method to update an internal range.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the internal range.
        internal_range_id: The ID of the internal range to update.
    """
    internal_range = networkconnectivity_v1.InternalRange(
        name=f"projects/{project_id}/locations/{location_id}/internalRanges/{internal_range_id}",
        description="Updated internal range description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_internal_range(
            internal_range=internal_range,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated internal range: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateInternalRange request failed for internal range {internal_range_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkconnectivity_v1_internalrangeservice_internalrange_update]