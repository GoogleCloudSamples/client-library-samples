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

# [START bigqueryreservation_v1_reservationservice_reservationgroup_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

client = bigquery_reservation_v1.ReservationServiceClient()


def create_reservation_group(
    reservation_group_id: str, project_id: str, location_id: str
) -> None:
    """Creates a BigQuery reservation group.

    Args:
        reservation_group_id: Caller-chosen identifier for the new reservation
          group. Must contain only lowercase alphanumeric characters or dashes,
          start with a letter, not end with a dash, and be at most 64 characters
          (for example, 'example-reservation-group').
        project_id: Google Cloud project ID.
        location_id: The BigQuery location for the reservation group (for
          example, 'us-central1' or 'US').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    reservation_group = bigquery_reservation_v1.ReservationGroup()

    request = bigquery_reservation_v1.CreateReservationGroupRequest(
        parent=parent,
        reservation_group_id=reservation_group_id,
        reservation_group=reservation_group,
    )

    try:
        response = client.create_reservation_group(request=request)
        print(f"Created reservation group: {response.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"Error: Verify that the reservation group ID is unique and try again: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateReservationGroup failed for reservation group {reservation_group_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_reservationgroup_create]