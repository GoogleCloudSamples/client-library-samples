// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_channel_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.eventarc.v1.ChannelName;
import com.google.cloud.eventarc.v1.EventarcClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteChannel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String channelId = "example-channel_id";
    deleteChannel(projectId, locationId, channelId);
  }

  public static void deleteChannel(String projectId, String locationId, String channelId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String name = ChannelName.of(projectId, locationId, channelId).toString();
      client.deleteChannelAsync(name).get();
      System.out.println("Deleted channel: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the channel exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteChannel request failed for channel "
              + channelId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteChannel operation interrupted for channel "
              + channelId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteChannel operation failed for channel "
              + channelId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END eventarc_v1_eventarc_channel_delete]