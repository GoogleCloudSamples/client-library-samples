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

# [START bigqueryreservation_v1_reservationservice_assignment_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1
from google.protobuf import field_mask_pb2


def update_assignment(
    project_id: str,
    location_id: str,
    reservation_id: str,
    assignment_id: str,
) -> None:
    """Updates the precedence of an existing BigQuery reservation assignment.

    Args:
        project_id: The Google Cloud project ID containing the reservation.
        location_id: The BigQuery location matching the reservation.
        reservation_id: The ID of an existing BigQuery reservation.
        assignment_id: The ID of an existing assignment to update.
    """
    client = bigquery_reservation_v1.ReservationServiceClient()

    assignment_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"reservations/{reservation_id}/assignments/{assignment_id}"
    )
    assignment = bigquery_reservation_v1.Assignment(
        name=assignment_name,
        precedence=10,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["precedence"])

    try:
        response = client.update_assignment(
            assignment=assignment,
            update_mask=update_mask,
        )
        print(f"Updated assignment: {response.name}")
        print(f"Assignment precedence: {response.precedence}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_assignment failed for project_id={project_id} "
            f"location_id={location_id} reservation_id={reservation_id} "
            f"assignment_id={assignment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigqueryreservation_v1_reservationservice_assignment_update]