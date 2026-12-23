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

# [START bigqueryreservation_v1_reservationservice_reservation_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1
from google.protobuf import field_mask_pb2

client = bigquery_reservation_v1.ReservationServiceClient()


def update_reservation(project_id: str, location_id: str, reservation_id: str) -> None:
    """Use the update_reservation method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the reservation.
        reservation_id: The ID of the reservation to update. Must start with a letter, contain only lowercase alphanumeric characters or dashes, not end with a dash, and have a maximum length of 64 characters.
    """
    reservation = bigquery_reservation_v1.Reservation(
        name=f"projects/{project_id}/locations/{location_id}/reservations/{reservation_id}",
        labels={"environment": "staging"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        response = client.update_reservation(
            reservation=reservation,
            update_mask=update_mask,
        )
        print(f"Updated reservation: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the reservation exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateReservation request failed for reservation {reservation_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_reservation_update]