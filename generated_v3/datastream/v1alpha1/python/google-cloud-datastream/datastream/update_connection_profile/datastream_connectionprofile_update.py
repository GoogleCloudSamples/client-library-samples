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

# [START datastream_v1alpha1_datastream_connectionprofile_update]
import sys

import google.api_core.exceptions
from google.cloud import datastream_v1alpha1
from google.protobuf import field_mask_pb2

client = datastream_v1alpha1.DatastreamClient()


def update_connection_profile(
    project_id: str, location_id: str, connection_profile_id: str
) -> None:
    """Updates the display name of an existing Datastream connection profile.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        connection_profile_id: The identifier of the existing connection profile to update.
    """
    connection_profile = datastream_v1alpha1.ConnectionProfile(
        name=f"projects/{project_id}/locations/{location_id}/connectionProfiles/{connection_profile_id}",
        display_name="Updated Connection Profile",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_connection_profile(
            connection_profile=connection_profile,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated connection profile: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateConnectionProfile failed for connection profile {connection_profile_id} "
            f"in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END datastream_v1alpha1_datastream_connectionprofile_update]