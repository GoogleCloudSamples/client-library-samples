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

# [START datastream_v1_datastream_connectionprofile_update]
import sys

import google.api_core.exceptions
import google.api_core.retry
from google.cloud import datastream_v1
from google.protobuf import field_mask_pb2


def update_connection_profile(
    project_id: str, location_id: str, connection_profile_id: str
) -> None:
    """Updates an existing connection profile in Datastream.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Datastream location ID.
        connection_profile_id: The ID of the connection profile to update.
    """
    client = datastream_v1.DatastreamClient()

    connection_profile = datastream_v1.ConnectionProfile(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/connectionProfiles/{connection_profile_id}"
        ),
        display_name="updated-connection-profile",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    # Datastream returns 409 Conflict if the resource is still being created.
    retry_policy = google.api_core.retry.Retry(
        predicate=google.api_core.retry.if_exception_type(
            google.api_core.exceptions.Conflict,
            google.api_core.exceptions.Aborted,
            google.api_core.exceptions.ServiceUnavailable,
        ),
        initial=2.0,
        maximum=15.0,
        multiplier=2.0,
        timeout=300.0,
    )

    try:
        operation = client.update_connection_profile(
            connection_profile=connection_profile,
            update_mask=update_mask,
            retry=retry_policy,
        )
        response = operation.result()
        print(f"Updated connection profile: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateConnectionProfile request failed for connection profile "
            f"{connection_profile_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datastream_v1_datastream_connectionprofile_update]