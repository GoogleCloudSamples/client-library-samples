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

# [START oracledatabase_v1_oracledatabase_databasecharactersets_list]
import sys

import google.api_core.exceptions
from google.cloud import oracledatabase_v1


def list_database_character_sets(project_id: str, location_id: str) -> None:
    """Lists Oracle database character sets in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
    """
    client = oracledatabase_v1.OracleDatabaseClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = oracledatabase_v1.ListDatabaseCharacterSetsRequest(
        parent=parent,
    )

    try:
        response = client.list_database_character_sets(request=request)
        for character_set in response:
            print(f"Character set: {character_set.name}")
    except google.api_core.exceptions.BadRequest as e:
        if "ENTITLEMENT_NOT_FOUND" in str(e):
            print(
                "A Google Cloud Marketplace order is required to list database"
                " character sets."
            )
        else:
            print(
                "Error: Check that the parent format and request parameters are"
                f" valid: {e}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the parent resource exists and the identifiers are"
            f" correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDatabaseCharacterSets request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END oracledatabase_v1_oracledatabase_databasecharactersets_list]