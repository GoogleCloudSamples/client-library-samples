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

# [START capacityplanner_v1beta_usageservice_query_reservations]
import sys

import google.api_core.exceptions
from google.cloud import capacityplanner_v1beta


def query_reservations(project_id: str, location_id: str) -> None:
    """Queries reservations for a Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    client = capacityplanner_v1beta.UsageServiceClient()

    cloud_resource_type = "gce-vcpus"
    parent = f"projects/{project_id}/locations/{location_id}"
    reservation_type = (
        capacityplanner_v1beta.QueryReservationsRequest.ReservationType.RESERVATION_TYPE_ALLOCATION
    )
    reservation_data_level = (
        capacityplanner_v1beta.QueryReservationsRequest.ReservationDataLevel.RESERVATION_DATA_LEVEL_PER_RESERVATION
    )

    request = capacityplanner_v1beta.QueryReservationsRequest(
        parent=parent,
        cloud_resource_type=cloud_resource_type,
        machine_family="n1",
        reservation_type=reservation_type,
        reservation_data_level=reservation_data_level,
    )

    try:
        response = client.query_reservations(request=request, timeout=60.0)
        print(f"Queried reservations for {parent}:")
        for reservation in response.reservations:
            print(reservation)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to query reservations for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END capacityplanner_v1beta_usageservice_query_reservations]