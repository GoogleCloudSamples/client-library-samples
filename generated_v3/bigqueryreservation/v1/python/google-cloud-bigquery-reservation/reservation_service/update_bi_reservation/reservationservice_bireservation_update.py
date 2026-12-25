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

# [START bigqueryreservation_v1_reservationservice_bireservation_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1
from google.protobuf import field_mask_pb2

client = bigquery_reservation_v1.ReservationServiceClient()


def update_bi_reservation(project_id: str, location_id: str) -> None:
    """Updates a BigQuery BI reservation's capacity.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The BigQuery location of the BI reservation.
    """
    # Size in bytes, for example 1073741824 bytes (1 GiB) or 0 to release capacity
    bi_reservation = bigquery_reservation_v1.BiReservation(
        name=f"projects/{project_id}/locations/{location_id}/biReservation",
        size=1073741824,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["size"])

    try:
        response = client.update_bi_reservation(
            bi_reservation=bi_reservation,
            update_mask=update_mask,
        )
        print(f"Updated BI reservation: {response.name} with size: {response.size} bytes")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateBiReservation request failed for biReservation in "
            f"project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_bireservation_update]