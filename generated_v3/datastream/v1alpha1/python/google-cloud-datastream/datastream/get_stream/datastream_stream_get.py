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

# [START datastream_v1alpha1_datastream_stream_get]
import sys

import google.api_core.exceptions
from google.cloud import datastream_v1alpha1

client = datastream_v1alpha1.DatastreamClient()


def get_stream(project_id: str, location_id: str, stream_id: str) -> None:
    """Use the get_stream method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region.
        stream_id: The stream identifier, defined by the caller when the stream was created.
    """
    name = f"projects/{project_id}/locations/{location_id}/streams/{stream_id}"

    request = datastream_v1alpha1.GetStreamRequest(name=name)

    try:
        response = client.get_stream(request=request)
        print(f"Stream retrieved: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetStream request failed for stream {stream_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datastream_v1alpha1_datastream_stream_get]