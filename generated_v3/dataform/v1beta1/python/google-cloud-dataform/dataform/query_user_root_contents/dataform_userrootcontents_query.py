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

# [START dataform_v1beta1_dataform_query_user_root_contents]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1


def query_user_root_contents(project_id: str, location_id: str) -> None:
    """Queries user root contents in a Dataform location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataform resources are
          located (for example, 'us-central1').
    """
    client = dataform_v1beta1.DataformClient()

    location = f"projects/{project_id}/locations/{location_id}"

    request = dataform_v1beta1.QueryUserRootContentsRequest(
        location=location,
    )

    try:
        response = client.query_user_root_contents(request=request)
        print(f"Successfully queried user root contents for {location}:")
        for entry in response:
            print(entry)
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project and location exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: QueryUserRootContents request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_query_user_root_contents]