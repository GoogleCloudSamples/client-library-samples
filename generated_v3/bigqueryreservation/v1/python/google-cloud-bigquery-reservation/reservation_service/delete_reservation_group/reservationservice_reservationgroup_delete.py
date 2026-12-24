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

# [START bigqueryreservation_v1_reservationservice_reservationgroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

client = bigquery_reservation_v1.ReservationServiceClient()


def delete_reservation_group(
    project_id: str, location_id: str, reservation_group_id: str
) -> None:
    """Deletes a reservation group.

    Args:
        project_id: The Google Cloud project ID containing the reservation group.
        location_id: The location of the reservation group (for example, 'US', 'EU', or 'us-central1').
        reservation_group_id: The ID of the reservation group to delete. Must only contain lowercase alphanumeric characters or dashes, start with a letter, and not end with a dash. Maximum length is 64 characters.
    """
    name = f"projects/{project_id}/locations/{location_id}/reservationGroups/{reservation_group_id}"

    try:
        client.delete_reservation_group(name=name)
        print(f"Deleted reservation group: {name}")
    except google.api_core.exceptions.NotFound:
        print(
            f"error: reservation group not found (project_id={project_id}, location_id={location_id}, reservation_group_id={reservation_group_id})",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to delete reservation group (project_id={project_id}, location_id={location_id}, reservation_group_id={reservation_group_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END bigqueryreservation_v1_reservationservice_reservationgroup_delete]