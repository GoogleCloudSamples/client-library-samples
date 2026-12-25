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

# [START bigqueryreservation_v1_reservationservice_reservationgroup_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

client = bigquery_reservation_v1.ReservationServiceClient()


def get_reservation_group(project_id: str, location_id: str, reservation_group_id: str) -> None:
    """Use the get_reservation_group method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region (for example, us-central1 or US).
        reservation_group_id: The caller-assigned ID of the reservation group to retrieve. Must contain only lowercase alphanumeric characters or dashes, start with a letter, not end with a dash, and be at most 64 characters.
    """
    name = f"projects/{project_id}/locations/{location_id}/reservationGroups/{reservation_group_id}"

    request = bigquery_reservation_v1.GetReservationGroupRequest(
        name=name,
    )

    try:
        response = client.get_reservation_group(request=request)
        print(f"Retrieved reservation group: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(f"Error: Check that the resource exists and the ID is correct: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: GetReservationGroup request failed for reservation group {reservation_group_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_reservationgroup_get]