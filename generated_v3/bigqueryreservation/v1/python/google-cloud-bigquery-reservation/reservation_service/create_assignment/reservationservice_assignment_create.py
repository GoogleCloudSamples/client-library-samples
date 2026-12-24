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

# [START bigqueryreservation_v1_reservationservice_assignment_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1


def create_assignment(project_id: str, location_id: str, reservation_id: str) -> None:
    """Creates an assignment for a BigQuery reservation.

    Args:
        project_id: The Google Cloud project ID that owns the reservation.
        location_id: The location of the reservation (for example, 'US', 'EU', or 'us-central1').
        reservation_id: The ID of the existing reservation to assign.
    """
    client = bigquery_reservation_v1.ReservationServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/reservations/{reservation_id}"
    )
    assignment = bigquery_reservation_v1.Assignment(
        assignee=f"projects/{project_id}",
        job_type=bigquery_reservation_v1.Assignment.JobType.QUERY,
    )

    try:
        response = client.create_assignment(parent=parent, assignment=assignment)
        print(f"Resource ID: {response.name}")
        print(f"Assignee: {response.assignee}")
        print(f"Job Type: {response.job_type.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create assignment (project_id={project_id}, location_id={location_id}, reservation_id={reservation_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END bigqueryreservation_v1_reservationservice_assignment_create]