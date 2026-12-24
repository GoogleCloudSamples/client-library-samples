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

package main

// [START redis_v1beta1_cloudredis_import_instance]

import (
	"context"
	"fmt"
	"io"

	redis "cloud.google.com/go/redis/apiv1beta1"
	redispb "cloud.google.com/go/redis/apiv1beta1/redispb"
)

// importInstance imports data from Cloud Storage into a Cloud Memorystore for Redis instance.
func importInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, bucketName string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)
	uri := fmt.Sprintf("gs://%s/dump.rdb", bucketName)
	inputConfig := &redispb.InputConfig{
		Source: &redispb.InputConfig_GcsSource{
			GcsSource: &redispb.GcsSource{
				Uri: uri,
			},
		},
	}

	client, err := redis.NewCloudRedisClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudRedisClient failed: %w", err)
	}
	defer client.Close()

	req := &redispb.ImportInstanceRequest{
		Name:        name,
		InputConfig: inputConfig,
	}

	op, err := client.ImportInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportInstance failed: %w", err)
	}

	instance, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for import operation failed: %w", err)
	}

	fmt.Fprintf(w, "Imported instance: %s\n", instance.GetName())
	return nil
}

// [END redis_v1beta1_cloudredis_import_instance]