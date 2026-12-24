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

# [START eventarc_v1_eventarc_provider_get]
import sys

from google.api_core import exceptions
from google.cloud import eventarc_v1

client = eventarc_v1.EventarcClient()


def get_provider(project_id: str, location_id: str, provider_id: str) -> None:
    """Retrieve an Eventarc provider.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location.
        provider_id: The identifier of the Eventarc provider. Sourced from an existing provider or ListProviders response.
    """
    name = f"projects/{project_id}/locations/{location_id}/providers/{provider_id}"

    try:
        response = client.get_provider(name=name)
        print(f"Retrieved provider: {response.name}")
        print(f"Display name: {response.display_name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetProvider request failed for provider {provider_id} in "
            f"location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END eventarc_v1_eventarc_provider_get]