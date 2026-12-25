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

# [START datastream_v1alpha1_datastream_fetch_errors]
import sys
import time

import google.api_core.exceptions
from google.cloud import datastream_v1alpha1


def fetch_errors(project_id: str, location_id: str, stream_id: str) -> None:
    """Fetches errors for an existing Datastream stream.

    Args:
        project_id: Google Cloud project ID of the existing stream.
        location_id: Google Cloud region where the stream is located.
        stream_id: ID of the Datastream stream.
    """
    client = datastream_v1alpha1.DatastreamClient()
    stream_name = client.stream_path(project_id, location_id, stream_id)
    request = datastream_v1alpha1.FetchErrorsRequest(stream=stream_name)

    deadline = time.time() + 180
    while True:
        try:
            operation = client.fetch_errors(request=request)
            operation.result()
            print(f"Fetch errors operation completed for stream: {stream_id}")
            break
        except google.api_core.exceptions.Conflict as e:
            if time.time() >= deadline:
                print(
                    f"Error: FetchErrors request failed for stream {stream_id} in project"
                    f" {project_id} and location {location_id}: {e}",
                    file=sys.stderr,
                )
                break
            time.sleep(5)
        except google.api_core.exceptions.NotFound as e:
            print(
                f"Error: Check that the stream exists and the ID is correct: {e}",
                file=sys.stderr,
            )
            break
        except google.api_core.exceptions.GoogleAPICallError as e:
            print(
                f"Error: FetchErrors request failed for stream {stream_id} in project"
                f" {project_id} and location {location_id}: {e}",
                file=sys.stderr,
            )
            break
# [END datastream_v1alpha1_datastream_fetch_errors]