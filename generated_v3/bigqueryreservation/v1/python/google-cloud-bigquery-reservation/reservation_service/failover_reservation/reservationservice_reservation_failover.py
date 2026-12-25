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

# [START bigqueryreservation_v1_reservationservice_failover_reservation]
import enum
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

FailoverMode = getattr(
    bigquery_reservation_v1,
    "FailoverMode",
    getattr(bigquery_reservation_v1.FailoverReservationRequest, "FailoverMode", None),
)
if FailoverMode is None:

    class FailoverMode(enum.Enum):
        SOFT = "SOFT"


def failover_reservation(
    project_id: str, location_id: str, reservation_id: str
) -> None:
    """Promotes a secondary reservation replica to primary.

    Args:
        project_id: The Google Cloud project ID that owns the reservation.
        location_id: The secondary location being promoted to primary.
        reservation_id: The ID of the reservation to fail over.
    """
    client = bigquery_reservation_v1.ReservationServiceClient()

    name = f"projects/{project_id}/locations/{location_id}/reservations/{reservation_id}"
    failover_mode = FailoverMode.SOFT

    request = bigquery_reservation_v1.FailoverReservationRequest(name=name)

    try:
        response = client.failover_reservation(request=request)
        print(f"Promoted secondary replica to primary: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the reservation exists and the reservation ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the specified location is the secondary replica and ready for failover: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FailoverReservation request failed for reservation {reservation_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_failover_reservation]