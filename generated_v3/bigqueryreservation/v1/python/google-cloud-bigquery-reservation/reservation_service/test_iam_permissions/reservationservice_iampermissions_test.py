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

# [START bigqueryreservation_v1_reservationservice_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1
from google.iam.v1 import iam_policy_pb2

client = bigquery_reservation_v1.ReservationServiceClient()


def test_iam_permissions(
    project_id: str, location_id: str, reservation_id: str
) -> None:
    """Tests IAM permissions for a BigQuery reservation.

    Args:
        project_id: The Google Cloud project ID that owns the reservation.
        location_id: The geographic location where the reservation is hosted, such as 'us-central1' or 'US'.
        reservation_id: The ID of the reservation to test permissions for. Must contain only lowercase letters, numbers, or dashes, starting with a letter.
    """
    permissions = ["bigquery.reservations.get", "bigquery.reservations.update"]
    resource = f"projects/{project_id}/locations/{location_id}/reservations/{reservation_id}"

    try:
        request = iam_policy_pb2.TestIamPermissionsRequest(
            resource=resource,
            permissions=permissions,
        )
        response = client.test_iam_permissions(request=request)
        print(f"Allowed permissions: {response.permissions}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: TestIamPermissions request failed for reservation {reservation_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_test_iam_permissions]