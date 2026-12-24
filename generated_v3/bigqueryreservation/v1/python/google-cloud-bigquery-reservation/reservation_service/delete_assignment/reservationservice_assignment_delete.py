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

# [START bigqueryreservation_v1_reservationservice_assignment_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

client = bigquery_reservation_v1.ReservationServiceClient()


def delete_assignment(
    project_id: str, location_id: str, reservation_id: str, assignment_id: str
) -> None:
    """Delete an assignment from a BigQuery reservation.

    Args:
        project_id: The Google Cloud project ID that owns the BigQuery reservation.
        location_id: The location of the reservation (for example, 'US', 'EU', or 'us-central1').
        reservation_id: The caller-specified ID of the reservation containing the assignment.
        assignment_id: The server-generated or caller-specified ID of the assignment to delete.
    """
    name = client.assignment_path(
        project_id, location_id, reservation_id, assignment_id
    )

    try:
        client.delete_assignment(name=name)
        print(f"Deleted assignment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete assignment {assignment_id} in reservation "
            f"{reservation_id} (project_id={project_id}, location_id={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END bigqueryreservation_v1_reservationservice_assignment_delete]